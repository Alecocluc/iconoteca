package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GenderIntersex: ImageVector
    get() {
        if (_GenderIntersex != null) {
            return _GenderIntersex!!
        }
        _GenderIntersex = ImageVector.Builder(
            name = "GenderIntersex",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 20f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(11f)
                lineTo(163.36f, 59.67f)
                arcTo(68f, 68f, 0f, true, false, 108f, 178.92f)
                verticalLineTo(188f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(132f)
                verticalLineToRelative(-9.08f)
                arcTo(67.93f, 67.93f, 0f, false, false, 178.9f, 78.08f)
                lineTo(196f, 61f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 208f, 20f)
                close()
                moveTo(120f, 156f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 120f, 156f)
                close()
            }
        }.build()
        return _GenderIntersex!!
    }

@Suppress("ObjectPropertyName")
private var _GenderIntersex: ImageVector? = null
