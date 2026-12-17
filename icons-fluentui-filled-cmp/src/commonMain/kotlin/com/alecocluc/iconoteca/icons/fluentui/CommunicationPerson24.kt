package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommunicationPerson24: ImageVector
    get() {
        if (_CommunicationPerson24 != null) {
            return _CommunicationPerson24!!
        }
        _CommunicationPerson24 = ImageVector.Builder(
            name = "CommunicationPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 13f)
                arcToRelative(8f, 8f, 0f, false, true, 15.8f, -1.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.16f, 2.7f)
                arcToRelative(10f, 10f, 0f, true, false, -17.03f, 6.12f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                arcTo(7.97f, 7.97f, 0f, false, true, 4f, 13f)
                close()
                moveToRelative(13.7f, -1.9f)
                arcToRelative(6f, 6f, 0f, true, false, -9.94f, 6.14f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, -1.41f)
                arcToRelative(4f, 4f, 0f, true, true, 6.74f, -3.68f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.78f, -1.06f)
                close()
                moveTo(10f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(11f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _CommunicationPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationPerson24: ImageVector? = null
