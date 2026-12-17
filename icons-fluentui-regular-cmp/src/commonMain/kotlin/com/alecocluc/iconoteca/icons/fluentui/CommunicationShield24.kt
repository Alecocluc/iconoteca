package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommunicationShield24: ImageVector
    get() {
        if (_CommunicationShield24 != null) {
            return _CommunicationShield24!!
        }
        _CommunicationShield24 = ImageVector.Builder(
            name = "CommunicationShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcTo(8.5f, 8.5f, 0f, false, false, 5.98f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(10f, 10f, 0f, true, true, 17.03f, -6.1f)
                arcToRelative(5.24f, 5.24f, 0f, false, true, -1.45f, -0.78f)
                verticalLineTo(12f)
                curveToRelative(0f, -4.7f, -3.8f, -8.5f, -8.5f, -8.5f)
                close()
                moveToRelative(1.06f, 10.77f)
                curveToRelative(0.16f, -0.59f, 0.65f, -0.98f, 1.16f, -1.12f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1.17f, 1.12f)
                close()
                moveToRelative(4.24f, -2.78f)
                curveToRelative(0.3f, -0.31f, 0.71f, -0.47f, 1.12f, -0.49f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -11.01f, 5.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                arcTo(5f, 5f, 0f, true, true, 17f, 11.78f)
                lineToRelative(0.3f, -0.3f)
                close()
                moveTo(11f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(7.99f, 0.2f)
                curveToRelative(0.65f, 0.65f, 1.9f, 1.68f, 3.45f, 1.9f)
                curveToRelative(0.3f, 0.04f, 0.56f, 0.28f, 0.56f, 0.58f)
                verticalLineToRelative(2.84f)
                curveToRelative(0f, 3.82f, -3.58f, 5.2f, -4.35f, 5.46f)
                curveToRelative(-0.1f, 0.03f, -0.2f, 0.03f, -0.3f, 0f)
                curveToRelative(-0.77f, -0.26f, -4.35f, -1.64f, -4.35f, -5.46f)
                verticalLineToRelative(-2.84f)
                curveToRelative(0f, -0.3f, 0.25f, -0.54f, 0.56f, -0.59f)
                arcToRelative(6.44f, 6.44f, 0f, false, false, 3.45f, -1.9f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.98f, 0f)
                close()
            }
        }.build()
        return _CommunicationShield24!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationShield24: ImageVector? = null
