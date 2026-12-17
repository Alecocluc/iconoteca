package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut28: ImageVector
    get() {
        if (_Cut28 != null) {
            return _Cut28!!
        }
        _Cut28 = ImageVector.Builder(
            name = "Cut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.45f, 2.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 0.28f)
                lineToRelative(9.29f, 13.92f)
                arcTo(4.99f, 4.99f, 0f, false, true, 25f, 21f)
                arcToRelative(5f, 5f, 0f, true, true, -8.55f, -3.52f)
                lineTo(14f, 13.8f)
                lineToRelative(-2.45f, 3.68f)
                arcTo(4.98f, 4.98f, 0f, false, true, 8f, 26f)
                arcToRelative(5f, 5f, 0f, true, true, 1.88f, -9.63f)
                lineTo(12.8f, 12f)
                lineTo(7.17f, 3.55f)
                arcToRelative(1f, 1f, 0f, false, true, 0.28f, -1.38f)
                close()
                moveTo(8f, 18f)
                arcToRelative(3f, 3f, 0f, true, false, 1.81f, 0.6f)
                lineToRelative(-0.15f, -0.1f)
                arcTo(2.98f, 2.98f, 0f, false, false, 8f, 18f)
                close()
                moveToRelative(12f, 0f)
                curveToRelative(-0.62f, 0f, -1.19f, 0.19f, -1.66f, 0.5f)
                lineToRelative(-0.15f, 0.1f)
                arcTo(3f, 3f, 0f, true, false, 20f, 18f)
                close()
                moveToRelative(-0.83f, -15.55f)
                arcToRelative(1f, 1f, 0f, false, true, 1.66f, 1.1f)
                lineTo(15.8f, 11.1f)
                lineToRelative(-1.2f, -1.8f)
                lineToRelative(4.57f, -6.85f)
                close()
            }
        }.build()
        return _Cut28!!
    }

@Suppress("ObjectPropertyName")
private var _Cut28: ImageVector? = null
