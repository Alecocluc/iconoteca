package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MouseSimple: ImageVector
    get() {
        if (_MouseSimple != null) {
            return _MouseSimple!!
        }
        _MouseSimple = ImageVector.Builder(
            name = "MouseSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 20f)
                horizontalLineTo(112f)
                arcTo(60.07f, 60.07f, 0f, false, false, 52f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, 60f)
                horizontalLineToRelative(32f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, 60f, -60f)
                verticalLineTo(80f)
                arcTo(60.07f, 60.07f, 0f, false, false, 144f, 20f)
                close()
                moveToRelative(52f, 156f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                horizontalLineTo(112f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                verticalLineTo(80f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, 52f, -52f)
                horizontalLineToRelative(32f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, 52f, 52f)
                close()
                moveTo(132f, 64f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _MouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MouseSimple: ImageVector? = null
