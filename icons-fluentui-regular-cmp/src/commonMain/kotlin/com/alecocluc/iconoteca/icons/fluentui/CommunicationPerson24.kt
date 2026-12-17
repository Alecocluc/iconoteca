package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommunicationPerson24: ImageVector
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
                moveTo(3.5f, 13f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 16.88f, -1.46f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.58f, 2.4f)
                arcToRelative(10f, 10f, 0f, true, false, -17.03f, 6.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.05f, -1.05f)
                arcTo(8.47f, 8.47f, 0f, false, true, 3.5f, 13f)
                close()
                moveToRelative(14.7f, -1.99f)
                arcTo(6.5f, 6.5f, 0f, true, false, 7.4f, 17.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.07f, -1.06f)
                arcToRelative(5f, 5f, 0f, true, true, 8.3f, -5.07f)
                curveToRelative(0.42f, -0.25f, 0.9f, -0.41f, 1.42f, -0.46f)
                close()
                moveTo(9.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(2.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(9f, 2.5f)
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
