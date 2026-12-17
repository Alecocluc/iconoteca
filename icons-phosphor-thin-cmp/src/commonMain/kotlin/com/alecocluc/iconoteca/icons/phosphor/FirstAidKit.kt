package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FirstAidKit: ImageVector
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
                moveTo(216f, 68f)
                horizontalLineTo(172f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 84f, 56f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 216f, 68f)
                close()
                moveTo(92f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(68f)
                horizontalLineTo(92f)
                close()
                moveTo(220f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-64f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(148f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 156f, 144f)
                close()
            }
        }.build()
        return _FirstAidKit!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAidKit: ImageVector? = null
