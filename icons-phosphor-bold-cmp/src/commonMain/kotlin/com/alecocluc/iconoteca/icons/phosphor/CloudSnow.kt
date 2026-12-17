package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudSnow: ImageVector
    get() {
        if (_CloudSnow != null) {
            return _CloudSnow!!
        }
        _CloudSnow = ImageVector.Builder(
            name = "CloudSnow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 216f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 216f)
                close()
                moveToRelative(-64f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 112f, 200f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 64f, 200f)
                close()
                moveTo(236f, 92f)
                arcToRelative(80.09f, 80.09f, 0f, false, true, -80f, 80f)
                horizontalLineTo(76f)
                arcTo(56f, 56f, 0f, false, true, 76f, 60f)
                arcToRelative(56.89f, 56.89f, 0f, false, true, 6.39f, 0.36f)
                arcTo(80.08f, 80.08f, 0f, false, true, 236f, 92f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -112f, -3.31f)
                arcToRelative(12f, 12f, 0f, true, true, -24f, -1.38f)
                curveToRelative(0.06f, -1.11f, 0.15f, -2.21f, 0.26f, -3.31f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineToRelative(80f)
                arcTo(56.06f, 56.06f, 0f, false, false, 212f, 92f)
                close()
            }
        }.build()
        return _CloudSnow!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSnow: ImageVector? = null
