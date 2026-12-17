package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CommunicationShield16: ImageVector
    get() {
        if (_CommunicationShield16 != null) {
            return _CommunicationShield16!!
        }
        _CommunicationShield16 = ImageVector.Builder(
            name = "CommunicationShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.12f, 6.96f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.42f)
                curveToRelative(0.24f, 0.03f, 0.44f, 0.2f, 0.44f, 0.43f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(11.79f, 14.8f, 9f, 13.76f, 9f, 10.92f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 6.95f, 6.17f)
                arcToRelative(4.58f, 4.58f, 0f, false, true, -1.16f, -0.73f)
                arcToRelative(6f, 6f, 0f, true, false, -10.04f, 5.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.98f, 2.4f)
                curveToRelative(-0.15f, 0.06f, -0.3f, 0.14f, -0.44f, 0.24f)
                lineToRelative(-0.11f, 0.1f)
                lineToRelative(-0.28f, 0.24f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5.62f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                arcTo(4.49f, 4.49f, 0f, false, true, 8f, 3.5f)
                close()
                moveTo(8f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 1.85f, 1.25f)
                curveToRelative(-0.12f, 0.04f, -0.25f, 0.08f, -0.38f, 0.1f)
                lineToRelative(-0.27f, 0.05f)
                curveToRelative(-0.1f, 0.02f, -0.22f, 0.06f, -0.33f, 0.11f)
                arcTo(1f, 1f, 0f, true, false, 8f, 9f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                close()
            }
        }.build()
        return _CommunicationShield16!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationShield16: ImageVector? = null
