package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Couch: ImageVector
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
                moveTo(238f, 107.37f)
                verticalLineTo(72f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 72f)
                verticalLineToRelative(35.37f)
                arcTo(14f, 14f, 0f, false, false, 10f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(34f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineTo(210f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineToRelative(10f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(120f)
                arcTo(14f, 14f, 0f, false, false, 238f, 107.37f)
                close()
                moveTo(226f, 72f)
                verticalLineToRelative(34f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(70f)
                horizontalLineToRelative(90f)
                arcTo(2f, 2f, 0f, false, true, 226f, 72f)
                close()
                moveTo(32f, 70f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(68f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(120f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(30f)
                verticalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 32f, 70f)
                close()
                moveToRelative(202f, 98f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(120f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(16f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(120f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null
