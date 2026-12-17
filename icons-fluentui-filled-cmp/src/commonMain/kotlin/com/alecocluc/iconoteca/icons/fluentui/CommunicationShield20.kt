package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommunicationShield20: ImageVector
    get() {
        if (_CommunicationShield20 != null) {
            return _CommunicationShield20!!
        }
        _CommunicationShield20 = ImageVector.Builder(
            name = "CommunicationShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.12f, 9.96f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.41f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.44f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.19f, -3.39f, -1.22f, -3.39f, -4.06f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(0.19f)
                curveToRelative(-0.5f, -0.2f, -0.92f, -0.5f, -1.24f, -0.78f)
                lineToRelative(-0.19f, -0.17f)
                lineToRelative(-0.11f, -0.1f)
                lineToRelative(-0.02f, -0.01f)
                arcTo(6.5f, 6.5f, 0f, true, false, 5.4f, 14.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(5f, 5f, 0f, false, true, 4.89f, 3.94f)
                curveToRelative(-0.12f, 0.05f, -0.24f, 0.12f, -0.35f, 0.2f)
                lineToRelative(-0.11f, 0.1f)
                arcToRelative(5.2f, 5.2f, 0f, false, true, -0.93f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5.98f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                arcTo(4.99f, 4.99f, 0f, false, true, 10f, 5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 1.94f, 2.48f)
                curveToRelative(-0.45f, 0.18f, -0.87f, 0.58f, -0.93f, 1.18f)
                verticalLineToRelative(0.07f)
                arcTo(2f, 2f, 0f, true, true, 10f, 8f)
                close()
            }
        }.build()
        return _CommunicationShield20!!
    }

@Suppress("ObjectPropertyName")
private var _CommunicationShield20: ImageVector? = null
