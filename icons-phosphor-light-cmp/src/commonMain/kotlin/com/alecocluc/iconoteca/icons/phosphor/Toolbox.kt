package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Toolbox: ImageVector
    get() {
        if (_Toolbox != null) {
            return _Toolbox!!
        }
        _Toolbox = ImageVector.Builder(
            name = "Toolbox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 66f)
                horizontalLineTo(174f)
                verticalLineTo(56f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(104f)
                arcTo(22f, 22f, 0f, false, false, 82f, 56f)
                verticalLineTo(66f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 80f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 224f, 66f)
                close()
                moveTo(94f, 56f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(66f)
                horizontalLineTo(94f)
                close()
                moveTo(32f, 78f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(34f)
                horizontalLineTo(190f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(10f)
                horizontalLineTo(78f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(10f)
                horizontalLineTo(30f)
                verticalLineTo(80f)
                arcTo(2f, 2f, 0f, false, true, 32f, 78f)
                close()
                moveTo(224f, 194f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineTo(66f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(126f)
                horizontalLineTo(178f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(126f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 224f, 194f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null
