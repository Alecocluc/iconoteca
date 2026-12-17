package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cookies48: ImageVector
    get() {
        if (_Cookies48 != null) {
            return _Cookies48!!
        }
        _Cookies48 = ImageVector.Builder(
            name = "Cookies48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                arcTo(20f, 20f, 0f, false, true, 28.14f, 4.43f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.5f, 2.21f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, 1.95f, 9.68f)
                curveToRelative(0.51f, 0.13f, 0.89f, 0.58f, 0.93f, 1.11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 9.96f, 2.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.25f, 0.52f)
                arcTo(20f, 20f, 0f, true, true, 4f, 24f)
                close()
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 17.5f, 17.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.36f, -5.15f)
                arcToRelative(8f, 8f, 0f, false, true, -3.79f, -11.92f)
                curveToRelative(-0.45f, -0.03f, -0.9f, -0.05f, -1.35f, -0.05f)
                close()
                moveTo(26f, 24f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(16f, 34f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -16f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(14f, 18f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Cookies48!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies48: ImageVector? = null
