package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Basketball: ImageVector
    get() {
        if (_Basketball != null) {
            return _Basketball!!
        }
        _Basketball = ImageVector.Builder(
            name = "Basketball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(60f, 195.88f)
                horizontalLineToRelative(0f)
                lineToRelative(0.12f, 0.12f)
                close()
                moveTo(60f, 60f)
                horizontalLineToRelative(0f)
                arcToRelative(96.43f, 96.43f, 0f, false, false, 0f, 135.88f)
                arcToRelative(96.09f, 96.09f, 0f, false, false, 28f, -67.94f)
                arcTo(96.09f, 96.09f, 0f, false, false, 60f, 60f)
                close()
                moveToRelative(136f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(96.43f, 96.43f, 0f, false, false, 0f, 135.88f)
                arcTo(96.43f, 96.43f, 0f, false, false, 196f, 60f)
                close()
                moveToRelative(0f, 135.88f)
                lineToRelative(0.12f, 0.12f)
                lineToRelative(-0.12f, -0.12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(40.37f, 136f)
                horizontalLineTo(79.63f)
                arcTo(87.2f, 87.2f, 0f, false, true, 60f, 183.83f)
                arcTo(87.54f, 87.54f, 0f, false, true, 40.37f, 136f)
                close()
                moveTo(136f, 120f)
                verticalLineTo(40.37f)
                arcToRelative(87.59f, 87.59f, 0f, false, true, 48.68f, 20.37f)
                arcTo(103.06f, 103.06f, 0f, false, false, 160.3f, 120f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(95.7f)
                arcTo(103.06f, 103.06f, 0f, false, false, 71.32f, 60.74f)
                arcTo(87.59f, 87.59f, 0f, false, true, 120f, 40.37f)
                close()
                moveToRelative(-40.37f, 0f)
                horizontalLineTo(40.37f)
                arcTo(87.54f, 87.54f, 0f, false, true, 60f, 72.17f)
                arcTo(87.2f, 87.2f, 0f, false, true, 79.63f, 120f)
                close()
                moveTo(95.7f, 136f)
                horizontalLineTo(120f)
                verticalLineToRelative(79.63f)
                arcToRelative(87.59f, 87.59f, 0f, false, true, -48.68f, -20.37f)
                arcTo(103.09f, 103.09f, 0f, false, false, 95.7f, 136f)
                close()
                moveToRelative(40.3f, 0f)
                horizontalLineToRelative(24.3f)
                arcToRelative(103.09f, 103.09f, 0f, false, false, 24.38f, 59.26f)
                arcTo(87.59f, 87.59f, 0f, false, true, 136f, 215.63f)
                close()
                moveToRelative(40.37f, 0f)
                horizontalLineToRelative(39.26f)
                arcTo(87.54f, 87.54f, 0f, false, true, 196f, 183.83f)
                arcTo(87.2f, 87.2f, 0f, false, true, 176.37f, 136f)
                close()
                moveToRelative(0f, -16f)
                arcTo(87.2f, 87.2f, 0f, false, true, 196f, 72.17f)
                arcTo(87.54f, 87.54f, 0f, false, true, 215.63f, 120f)
                close()
            }
        }.build()
        return _Basketball!!
    }

@Suppress("ObjectPropertyName")
private var _Basketball: ImageVector? = null
