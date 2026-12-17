package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.UserLock: ImageVector
    get() {
        if (_UserLock != null) {
            return _UserLock!!
        }
        _UserLock = ImageVector.Builder(
            name = "UserLock",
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
                moveTo(19f, 16f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                verticalLineToRelative(2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9.5f, 15f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(2f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 7f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                close()
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(13.899f, 16f)
                horizontalLineToRelative(6.202f)
                arcToRelative(0.899f, 0.899f, 0f, false, true, 0.899f, 0.899f)
                verticalLineToRelative(3.202f)
                arcToRelative(0.899f, 0.899f, 0f, false, true, -0.899f, 0.899f)
                horizontalLineToRelative(-6.202f)
                arcToRelative(0.899f, 0.899f, 0f, false, true, -0.899f, -0.899f)
                verticalLineToRelative(-3.202f)
                arcToRelative(0.899f, 0.899f, 0f, false, true, 0.899f, -0.899f)
                close()
            }
        }.build()
        return _UserLock!!
    }

@Suppress("ObjectPropertyName")
private var _UserLock: ImageVector? = null
