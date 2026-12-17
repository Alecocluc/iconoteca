package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Briefcase: ImageVector
    get() {
        if (_Briefcase != null) {
            return _Briefcase!!
        }
        _Briefcase = ImageVector.Builder(
            name = "Briefcase",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 100f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(112f)
                arcTo(12f, 12f, 0f, false, true, 100f, 100f)
                close()
                moveTo(236f, 68f)
                verticalLineTo(196f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(68f)
                arcTo(20f, 20f, 0f, false, true, 40f, 48f)
                horizontalLineTo(76f)
                verticalLineTo(40f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(48f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(36f)
                arcTo(20f, 20f, 0f, false, true, 236f, 68f)
                close()
                moveTo(100f, 48f)
                horizontalLineToRelative(56f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveTo(44f, 72f)
                verticalLineToRelative(35.23f)
                arcTo(180.06f, 180.06f, 0f, false, false, 128f, 128f)
                arcToRelative(180f, 180f, 0f, false, false, 84f, -20.78f)
                verticalLineTo(72f)
                close()
                moveTo(212f, 192f)
                verticalLineTo(133.94f)
                arcTo(204.27f, 204.27f, 0f, false, true, 128f, 152f)
                arcToRelative(204.21f, 204.21f, 0f, false, true, -84f, -18.06f)
                verticalLineTo(192f)
                close()
            }
        }.build()
        return _Briefcase!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase: ImageVector? = null
