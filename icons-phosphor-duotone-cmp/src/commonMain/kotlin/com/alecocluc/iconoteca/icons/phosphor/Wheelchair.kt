package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Wheelchair: ImageVector
    get() {
        if (_Wheelchair != null) {
            return _Wheelchair!!
        }
        _Wheelchair = ImageVector.Builder(
            name = "Wheelchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.59f, 189.47f)
                arcToRelative(8f, 8f, 0f, false, false, -10.12f, -5.06f)
                lineToRelative(-17.42f, 5.81f)
                lineToRelative(-28.9f, -57.8f)
                arcTo(8f, 8f, 0f, false, false, 192f, 128f)
                horizontalLineTo(112f)
                verticalLineTo(104f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(112f)
                verticalLineTo(79f)
                arcToRelative(32f, 32f, 0f, true, false, -16f, 0f)
                verticalLineTo(89.81f)
                arcTo(72f, 72f, 0f, false, false, 112f, 232f)
                curveToRelative(33.52f, 0f, 63.69f, -22.71f, 71.75f, -54f)
                arcToRelative(8f, 8f, 0f, true, false, -15.5f, -4f)
                curveTo(162.09f, 198f, 137.91f, 216f, 112f, 216f)
                arcTo(56f, 56f, 0f, false, true, 96f, 106.34f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(83.05f)
                lineToRelative(29.79f, 59.58f)
                arcToRelative(8f, 8f, 0f, false, false, 9.69f, 4f)
                lineToRelative(24f, -8f)
                arcTo(8f, 8f, 0f, false, false, 255.59f, 189.47f)
                close()
                moveTo(88f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 48f)
                close()
            }
        }.build()
        return _Wheelchair!!
    }

@Suppress("ObjectPropertyName")
private var _Wheelchair: ImageVector? = null
