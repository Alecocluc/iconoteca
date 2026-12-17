package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommunicationPerson20: ImageVector
    get() {
        if (_CommunicationPerson20 != null) {
            return _CommunicationPerson20!!
        }
        _CommunicationPerson20 = ImageVector.Builder(
            name = "CommunicationPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 11f)
                arcToRelative(7f, 7f, 0f, false, true, 13.79f, -1.7f)
                curveToRelative(0.48f, 0.22f, 0.88f, 0.57f, 1.18f, 1f)
                arcToRelative(8f, 8f, 0f, true, false, -13.63f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                arcTo(6.98f, 6.98f, 0f, false, true, 3f, 11f)
                close()
                moveToRelative(11.64f, -1.87f)
                arcToRelative(5f, 5f, 0f, true, false, -8.18f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                arcTo(3.99f, 3.99f, 0f, false, true, 10f, 7f)
                arcToRelative(4f, 4f, 0f, false, true, 3.74f, 2.57f)
                curveToRelative(0.27f, -0.2f, 0.57f, -0.35f, 0.9f, -0.44f)
                close()
                moveTo(8f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(7.5f, 2f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _CommunicationPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationPerson20: ImageVector? = null
