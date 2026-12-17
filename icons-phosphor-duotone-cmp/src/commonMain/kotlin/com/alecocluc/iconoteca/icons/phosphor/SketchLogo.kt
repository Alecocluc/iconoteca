package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SketchLogo: ImageVector
    get() {
        if (_SketchLogo != null) {
            return _SketchLogo!!
        }
        _SketchLogo = ImageVector.Builder(
            name = "SketchLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 104f)
                lineTo(128f, 224f)
                lineTo(80f, 104f)
                lineToRelative(48f, -64f)
                horizontalLineToRelative(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 98.73f)
                lineToRelative(-56f, -64f)
                arcTo(8f, 8f, 0f, false, false, 184f, 32f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -6f, 2.73f)
                lineToRelative(-56f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 0.17f, 10.73f)
                lineToRelative(112f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 11.7f, 0f)
                lineToRelative(112f, -120f)
                arcTo(8f, 8f, 0f, false, false, 246f, 98.73f)
                close()
                moveTo(222.37f, 96f)
                horizontalLineTo(180f)
                lineTo(144f, 48f)
                horizontalLineToRelative(36.37f)
                close()
                moveTo(74.58f, 112f)
                lineToRelative(30.13f, 75.33f)
                lineTo(34.41f, 112f)
                close()
                moveToRelative(89.6f, 0f)
                lineTo(128f, 202.46f)
                lineTo(91.82f, 112f)
                close()
                moveTo(96f, 96f)
                lineToRelative(32f, -42.67f)
                lineTo(160f, 96f)
                close()
                moveToRelative(85.42f, 16f)
                horizontalLineToRelative(40.17f)
                lineToRelative(-70.3f, 75.33f)
                close()
                moveTo(75.63f, 48f)
                horizontalLineTo(112f)
                lineTo(76f, 96f)
                horizontalLineTo(33.63f)
                close()
            }
        }.build()
        return _SketchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SketchLogo: ImageVector? = null
