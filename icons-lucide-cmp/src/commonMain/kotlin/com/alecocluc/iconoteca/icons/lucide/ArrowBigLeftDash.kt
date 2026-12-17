package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.ArrowBigLeftDash: ImageVector
    get() {
        if (_ArrowBigLeftDash != null) {
            return _ArrowBigLeftDash!!
        }
        _ArrowBigLeftDash = ImageVector.Builder(
            name = "ArrowBigLeftDash",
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
                moveTo(13f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4.707f)
                arcToRelative(0.707f, 0.707f, 0f, false, false, -1.207f, -0.5f)
                lineToRelative(-6.94f, 6.94f)
                arcToRelative(1.207f, 1.207f, 0f, false, false, 0f, 1.707f)
                lineToRelative(6.94f, 6.94f)
                arcToRelative(0.707f, 0.707f, 0f, false, false, 1.207f, -0.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20f, 9f)
                verticalLineToRelative(6f)
            }
        }.build()
        return _ArrowBigLeftDash!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBigLeftDash: ImageVector? = null
