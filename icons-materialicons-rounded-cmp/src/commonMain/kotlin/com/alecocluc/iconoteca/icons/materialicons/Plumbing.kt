package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Plumbing: ImageVector
    get() {
        if (_Plumbing != null) {
            return _Plumbing!!
        }
        _Plumbing = ImageVector.Builder(
            name = "Plumbing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.28f, 4.93f)
                lineToRelative(-2.12f, -2.12f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineTo(11.5f, 5.64f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(2.12f, -2.12f)
                lineToRelative(3.54f, 3.54f)
                arcToRelative(3.012f, 3.012f, 0f, false, false, 0f, -4.25f)
                close()
                moveTo(5.49f, 13.77f)
                curveToRelative(0.59f, 0.59f, 1.54f, 0.59f, 2.12f, 0f)
                lineToRelative(2.47f, -2.47f)
                lineToRelative(-2.12f, -2.13f)
                lineToRelative(-2.47f, 2.47f)
                curveToRelative(-0.59f, 0.59f, -0.59f, 1.54f, 0f, 2.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.33f, 8.46f)
                lineToRelative(-0.71f, 0.71f)
                lineToRelative(-3.18f, -3.18f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, -2.12f, 0f)
                arcToRelative(1.49f, 1.49f, 0f, false, false, 0f, 2.12f)
                lineToRelative(3.18f, 3.18f)
                lineToRelative(-7f, 7f)
                curveToRelative(-0.7f, 0.7f, -0.88f, 1.84f, -0.29f, 2.65f)
                arcToRelative(2.005f, 2.005f, 0f, false, false, 3.05f, 0.26f)
                lineToRelative(9.19f, -9.2f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, -1.41f, -0.01f)
                close()
            }
        }.build()
        return _Plumbing!!
    }

@Suppress("ObjectPropertyName")
private var _Plumbing: ImageVector? = null
