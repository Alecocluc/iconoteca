package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BellSimple: ImageVector
    get() {
        if (_BellSimple != null) {
            return _BellSimple!!
        }
        _BellSimple = ImageVector.Builder(
            name = "BellSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 224f)
                close()
                moveToRelative(54.38f, -34f)
                arcTo(11.84f, 11.84f, 0f, false, true, 208f, 196f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 37.65f, 178f)
                curveTo(43.42f, 168f, 52f, 140.13f, 52f, 104f)
                arcToRelative(76f, 76f, 0f, true, true, 152f, 0f)
                curveToRelative(0f, 36.13f, 8.59f, 64f, 14.36f, 73.95f)
                arcTo(11.92f, 11.92f, 0f, false, true, 218.38f, 190f)
                close()
                moveToRelative(-6.95f, -8f)
                curveTo(204f, 169.17f, 196f, 139.31f, 196f, 104f)
                arcToRelative(68f, 68f, 0f, true, false, -136f, 0f)
                curveToRelative(0f, 35.32f, -8f, 65.17f, -15.44f, 78f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 4f)
                arcTo(3.91f, 3.91f, 0f, false, false, 48f, 188f)
                horizontalLineTo(208f)
                arcToRelative(3.91f, 3.91f, 0f, false, false, 3.44f, -2f)
                arcTo(4f, 4f, 0f, false, false, 211.43f, 182f)
                close()
            }
        }.build()
        return _BellSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimple: ImageVector? = null
