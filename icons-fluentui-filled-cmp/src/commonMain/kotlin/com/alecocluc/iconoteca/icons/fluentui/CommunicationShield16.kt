package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommunicationShield16: ImageVector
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
                curveToRelative(-0.47f, -0.2f, -0.88f, -0.49f, -1.2f, -0.76f)
                lineToRelative(-0.18f, -0.17f)
                lineToRelative(-0.11f, -0.1f)
                arcToRelative(1.51f, 1.51f, 0f, false, false, -0.36f, -0.2f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -9f, 5.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 1.06f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 2.75f)
                curveToRelative(1.63f, 0f, 3.04f, 0.91f, 3.75f, 2.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.2f, 0.14f)
                lineToRelative(-0.12f, 0.1f)
                curveToRelative(-0.23f, 0.22f, -0.54f, 0.47f, -0.9f, 0.68f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -4.48f, 3.02f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 11f)
                arcTo(4.24f, 4.24f, 0f, false, true, 8f, 3.75f)
                close()
                moveTo(8f, 6.5f)
                curveToRelative(0.6f, 0f, 1.12f, 0.36f, 1.36f, 0.87f)
                lineToRelative(-0.05f, 0.01f)
                curveToRelative(-0.56f, 0.08f, -1.22f, 0.51f, -1.3f, 1.28f)
                lineTo(8f, 8.8f)
                verticalLineToRelative(0.69f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                close()
            }
        }.build()
        return _CommunicationShield16!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationShield16: ImageVector? = null
