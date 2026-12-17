package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FirstAidKit: ImageVector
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
                moveTo(216f, 60f)
                horizontalLineTo(180f)
                verticalLineTo(52f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 52f)
                verticalLineToRelative(8f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 216f, 60f)
                close()
                moveTo(100f, 52f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(100f)
                close()
                moveTo(212f, 204f)
                horizontalLineTo(44f)
                verticalLineTo(84f)
                horizontalLineTo(212f)
                close()
                moveToRelative(-48f, -60f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 144f)
                close()
            }
        }.build()
        return _FirstAidKit!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAidKit: ImageVector? = null
