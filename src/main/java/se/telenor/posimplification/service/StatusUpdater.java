package se.telenor.posimplification.service;

import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.enums.GroupStage;

public interface StatusUpdater {
  void groupStarted(Group g, long now);
  void groupReadyForExternal(Group g, long now);
  void groupFailed(Group g, GroupStage stage, String failedItemId, String code, String msg, long now);
  void blockedReason(int groupId, String reason, long now);
}
