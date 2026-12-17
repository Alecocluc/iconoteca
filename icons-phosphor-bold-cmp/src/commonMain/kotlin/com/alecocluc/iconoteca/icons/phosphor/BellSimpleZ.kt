package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BellSimpleZ: ImageVector
    get() {
        if (_BellSimpleZ != null) {
            return _BellSimpleZ!!
        }
        _BellSimpleZ = ImageVector.Builder(
            name = "BellSimpleZ",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 140f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, -10f, -18.66f)
                lineTo(121.58f, 104f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 10f, 18.66f)
                lineTo(134.42f, 128f)
                horizontalLineTo(144f)
                arcTo(12f, 12f, 0f, false, true, 156f, 140f)
                close()
                moveToRelative(69.33f, 46f)
                arcTo(19.77f, 19.77f, 0f, false, true, 208f, 196f)
                horizontalLineTo(48f)
                arcToRelative(19.77f, 19.77f, 0f, false, true, -17.31f, -10f)
                arcToRelative(20.08f, 20.08f, 0f, false, true, 0.05f, -20.06f)
                curveTo(39.39f, 151f, 44f, 129.58f, 44f, 104f)
                arcToRelative(84f, 84f, 0f, false, true, 168f, 0f)
                curveToRelative(0f, 25.57f, 4.59f, 47f, 13.27f, 61.93f)
                arcTo(20.08f, 20.08f, 0f, false, true, 225.34f, 186f)
                close()
                moveToRelative(-24f, -14f)
                curveTo(192.49f, 154f, 188f, 131.13f, 188f, 104f)
                arcToRelative(60f, 60f, 0f, false, false, -120f, 0f)
                curveToRelative(0f, 27.14f, -4.48f, 50f, -13.33f, 68f)
                close()
                moveTo(160f, 212f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _BellSimpleZ!!
    }

@Suppress("ObjectPropertyName")
private var _BellSimpleZ: ImageVector? = null
