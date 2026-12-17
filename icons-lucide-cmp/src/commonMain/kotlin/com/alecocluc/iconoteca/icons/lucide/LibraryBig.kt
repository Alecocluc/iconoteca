package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.LibraryBig: ImageVector
    get() {
        if (_LibraryBig != null) {
            return _LibraryBig!!
        }
        _LibraryBig = ImageVector.Builder(
            name = "LibraryBig",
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
                moveTo(4f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 3f)
                verticalLineToRelative(18f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20.4f, 18.9f)
                curveToRelative(0.2f, 0.5f, -0.1f, 1.1f, -0.6f, 1.3f)
                lineToRelative(-1.9f, 0.7f)
                curveToRelative(-0.5f, 0.2f, -1.1f, -0.1f, -1.3f, -0.6f)
                lineTo(11.1f, 5.1f)
                curveToRelative(-0.2f, -0.5f, 0.1f, -1.1f, 0.6f, -1.3f)
                lineToRelative(1.9f, -0.7f)
                curveToRelative(0.5f, -0.2f, 1.1f, 0.1f, 1.3f, 0.6f)
                close()
            }
        }.build()
        return _LibraryBig!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryBig: ImageVector? = null
