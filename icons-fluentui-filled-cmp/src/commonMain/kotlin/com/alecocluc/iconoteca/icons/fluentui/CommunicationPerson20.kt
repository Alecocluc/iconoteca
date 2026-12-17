package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommunicationPerson20: ImageVector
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
                moveTo(10f, 4.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -4.6f, 11.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.05f)
                arcToRelative(8f, 8f, 0f, true, true, 13.63f, -6.35f)
                arcToRelative(3f, 3f, 0f, false, false, -1.76f, -1.21f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10f, 4.5f)
                close()
                moveToRelative(4.64f, 4.63f)
                arcToRelative(5f, 5f, 0f, true, false, -8.18f, 5.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 5.81f, -3.54f)
                arcToRelative(3f, 3f, 0f, false, true, 1.3f, -0.8f)
                close()
                moveTo(8f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(9.5f, 1f)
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
