package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Barricade: ImageVector
    get() {
        if (_Barricade != null) {
            return _Barricade!!
        }
        _Barricade = ImageVector.Builder(
            name = "Barricade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 80f)
                verticalLineToRelative(68f)
                lineTo(156f, 72f)
                horizontalLineToRelative(68f)
                arcTo(8f, 8f, 0f, false, true, 232f, 80f)
                close()
                moveTo(32f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(4f)
                lineToRelative(76f, 76f)
                horizontalLineToRelative(72f)
                lineTo(84f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                horizontalLineTo(184f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(168f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 224f, 64f)
                close()
                moveToRelative(0f, 64.69f)
                lineTo(175.31f, 80f)
                horizontalLineTo(224f)
                close()
                moveTo(80.69f, 80f)
                lineToRelative(72f, 72f)
                horizontalLineTo(103.31f)
                lineTo(32f, 80.69f)
                verticalLineTo(80f)
                close()
                moveTo(32f, 103.31f)
                lineTo(80.69f, 152f)
                horizontalLineTo(32f)
                close()
                moveTo(224f, 152f)
                horizontalLineTo(175.31f)
                lineToRelative(-72f, -72f)
                horizontalLineToRelative(49.38f)
                lineTo(224f, 151.32f)
                verticalLineTo(152f)
                close()
            }
        }.build()
        return _Barricade!!
    }

@Suppress("ObjectPropertyName")
private var _Barricade: ImageVector? = null
