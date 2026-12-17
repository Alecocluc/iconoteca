package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CommunicationShield24: ImageVector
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
                moveTo(12f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.65f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.41f)
                arcToRelative(10f, 10f, 0f, true, true, 17.03f, -6.1f)
                arcTo(5.76f, 5.76f, 0f, false, true, 20f, 11.78f)
                arcTo(8f, 8f, 0f, false, false, 12f, 4f)
                close()
                moveToRelative(5.3f, 7.49f)
                curveToRelative(0.18f, -0.19f, 0.4f, -0.32f, 0.63f, -0.4f)
                arcToRelative(6f, 6f, 0f, true, false, -10.17f, 5.15f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, -1.41f)
                arcToRelative(4f, 4f, 0f, true, true, 6.8f, -2.3f)
                arcToRelative(6.92f, 6.92f, 0f, false, false, 1.33f, -1.04f)
                close()
                moveTo(12f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(6.99f, 2.2f)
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
