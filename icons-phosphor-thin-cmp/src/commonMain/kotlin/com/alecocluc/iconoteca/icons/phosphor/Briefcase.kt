package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Briefcase: ImageVector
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
                moveTo(108f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(112f)
                arcTo(4f, 4f, 0f, false, true, 108f, 112f)
                close()
                moveTo(228f, 72f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 40f, 60f)
                horizontalLineTo(84f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(60f)
                horizontalLineToRelative(44f)
                arcTo(12f, 12f, 0f, false, true, 228f, 72f)
                close()
                moveTo(92f, 60f)
                horizontalLineToRelative(72f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 92f, 48f)
                close()
                moveTo(36f, 72f)
                verticalLineToRelative(44f)
                arcToRelative(188f, 188f, 0f, false, false, 92f, 24f)
                arcToRelative(188f, 188f, 0f, false, false, 92f, -24f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 36f, 72f)
                close()
                moveTo(220f, 200f)
                verticalLineTo(125.1f)
                arcTo(196.06f, 196.06f, 0f, false, true, 128f, 148f)
                arcToRelative(196f, 196f, 0f, false, true, -92f, -22.9f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, false, 220f, 200f)
                close()
            }
        }.build()
        return _Briefcase!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase: ImageVector? = null
