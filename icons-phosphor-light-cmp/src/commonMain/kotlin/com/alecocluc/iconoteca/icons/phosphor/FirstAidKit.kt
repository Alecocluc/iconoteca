package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FirstAidKit: ImageVector
    get() {
        if (_FirstAidKit != null) {
            return _FirstAidKit!!
        }
        _FirstAidKit = ImageVector.Builder(
            name = "FirstAidKit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 66f)
                horizontalLineTo(174f)
                verticalLineTo(56f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(104f)
                arcTo(22f, 22f, 0f, false, false, 82f, 56f)
                verticalLineTo(66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 216f, 66f)
                close()
                moveTo(94f, 56f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(66f)
                horizontalLineTo(94f)
                close()
                moveTo(218f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-60f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(150f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 158f, 144f)
                close()
            }
        }.build()
        return _FirstAidKit!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAidKit: ImageVector? = null
