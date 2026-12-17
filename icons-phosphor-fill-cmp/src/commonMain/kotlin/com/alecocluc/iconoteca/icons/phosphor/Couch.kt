package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Couch: ImageVector
    get() {
        if (_Couch != null) {
            return _Couch!!
        }
        _Couch = ImageVector.Builder(
            name = "Couch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(24f)
                arcTo(16f, 16f, 0f, false, true, 8f, 168f)
                verticalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(8f)
                arcTo(16f, 16f, 0f, false, true, 248f, 120f)
                close()
                moveToRelative(-56f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(140f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(68f)
                horizontalLineToRelative(56f)
                close()
                moveTo(20f, 88f)
                horizontalLineTo(32f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(56f)
                verticalLineTo(60f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineTo(84f)
                arcTo(4f, 4f, 0f, false, false, 20f, 88f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null
