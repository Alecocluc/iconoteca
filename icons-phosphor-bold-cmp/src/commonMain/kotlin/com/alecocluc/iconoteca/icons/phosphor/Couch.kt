package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Couch: ImageVector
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
                moveTo(244f, 104f)
                verticalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 72f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, -8f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(204f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(120f)
                arcTo(20f, 20f, 0f, false, false, 244f, 104f)
                close()
                moveToRelative(-24f, -4f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(4f)
                horizontalLineTo(140f)
                verticalLineTo(76f)
                horizontalLineToRelative(80f)
                close()
                moveTo(116f, 76f)
                verticalLineToRelative(48f)
                horizontalLineTo(68f)
                verticalLineToRelative(-4f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(36f)
                verticalLineTo(76f)
                close()
                moveToRelative(112f, 88f)
                horizontalLineTo(28f)
                verticalLineTo(124f)
                horizontalLineTo(44f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Couch!!
    }

@Suppress("ObjectPropertyName")
private var _Couch: ImageVector? = null
