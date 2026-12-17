package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.LoaderPinwheel: ImageVector
    get() {
        if (_LoaderPinwheel != null) {
            return _LoaderPinwheel!!
        }
        _LoaderPinwheel = ImageVector.Builder(
            name = "LoaderPinwheel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(22f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -10f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -10f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 20.7f)
                arcToRelative(1f, 1f, 0f, true, true, 5f, -8.7f)
                arcToRelative(1f, 1f, 0f, true, false, 5f, -8.6f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 5f, 8.6f)
                arcToRelative(1f, 1f, 0f, true, false, 5f, 8.6f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, -20f, 0f)
                close()
            }
        }.build()
        return _LoaderPinwheel!!
    }

@Suppress("ObjectPropertyName")
private var _LoaderPinwheel: ImageVector? = null
