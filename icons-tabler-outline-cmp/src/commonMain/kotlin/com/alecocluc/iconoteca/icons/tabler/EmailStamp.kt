package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.EmailStamp: ImageVector
    get() {
        if (_EmailStamp != null) {
            return _EmailStamp!!
        }
        _EmailStamp = ImageVector.Builder(
            name = "EmailStamp",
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
                moveTo(7.586f, 4.586f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, -0.586f)
                horizontalLineToRelative(-0.172f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.172f)
                arcToRelative(2f, 2f, 0f, false, false, 0.586f, 1.414f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.828f)
                arcToRelative(2f, 2f, 0f, false, false, -0.586f, 1.414f)
                verticalLineToRelative(0.344f)
                arcToRelative(2f, 2f, 0f, false, false, 0.586f, 1.414f)
                curveToRelative(0.4f, 0.4f, 0.595f, 0.928f, 0.585f, 1.452f)
                curveToRelative(-0.01f, 0.5f, -0.204f, 0.995f, -0.585f, 1.376f)
                arcToRelative(2f, 2f, 0f, false, false, -0.586f, 1.414f)
                verticalLineToRelative(0.172f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(0.172f)
                arcToRelative(2f, 2f, 0f, false, false, 1.414f, -0.586f)
                arcToRelative(2f, 2f, 0f, false, true, 2.828f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 1.414f, 0.586f)
                horizontalLineToRelative(0.344f)
                arcToRelative(2f, 2f, 0f, false, false, 1.414f, -0.586f)
                arcToRelative(2f, 2f, 0f, false, true, 2.828f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 1.414f, 0.586f)
                horizontalLineToRelative(0.172f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.172f)
                arcToRelative(2f, 2f, 0f, false, false, -0.586f, -1.414f)
                arcToRelative(1.996f, 1.996f, 0f, false, true, 0f, -2.828f)
                arcToRelative(2f, 2f, 0f, false, false, 0.586f, -1.414f)
                verticalLineToRelative(-0.344f)
                arcToRelative(2f, 2f, 0f, false, false, -0.586f, -1.414f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.828f)
                arcToRelative(2f, 2f, 0f, false, false, 0.586f, -1.414f)
                verticalLineToRelative(-0.172f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-0.172f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, 0.586f)
                arcToRelative(2f, 2f, 0f, false, true, -2.828f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, -0.586f)
                horizontalLineToRelative(-0.344f)
                arcToRelative(2f, 2f, 0f, false, false, -1.414f, 0.586f)
                arcToRelative(2f, 2f, 0f, false, true, -2.828f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 15f)
                curveToRelative(0f, -1.105f, 0.672f, -2f, 1.5f, -2f)
                horizontalLineToRelative(3f)
                curveToRelative(0.828f, 0f, 1.5f, 0.895f, 1.5f, 2f)
            }
        }.build()
        return _EmailStamp!!
    }

@Suppress("ObjectPropertyName")
private var _EmailStamp: ImageVector? = null
