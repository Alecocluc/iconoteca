package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Couch: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 240f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 106.17f)
                verticalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 72f)
                verticalLineToRelative(34.17f)
                arcTo(16f, 16f, 0f, false, false, 8f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(208f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                arcTo(16f, 16f, 0f, false, false, 240f, 106.17f)
                close()
                moveTo(224f, 104f)
                horizontalLineToRelative(-8f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(16f)
                horizontalLineTo(136f)
                verticalLineTo(72f)
                horizontalLineToRelative(88f)
                close()
                moveTo(120f, 72f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(32f)
                verticalLineTo(72f)
                close()
                moveToRelative(112f, 96f)
                horizontalLineTo(24f)
                verticalLineTo(120f)
                horizontalLineTo(40f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(120f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null
