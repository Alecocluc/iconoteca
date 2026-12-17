package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ProjectorScreen: ImageVector
    get() {
        if (_ProjectorScreen != null) {
            return _ProjectorScreen!!
        }
        _ProjectorScreen = ImageVector.Builder(
            name = "ProjectorScreen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 72f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 48f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 36f, 91.6f)
                verticalLineTo(164f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(23.22f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineToRelative(-4f)
                verticalLineTo(91.6f)
                arcTo(20f, 20f, 0f, false, false, 236f, 72f)
                close()
                moveTo(44f, 52f)
                horizontalLineTo(212f)
                verticalLineTo(68f)
                horizontalLineTo(44f)
                close()
                moveTo(60f, 164f)
                verticalLineTo(92f)
                horizontalLineTo(196f)
                verticalLineToRelative(72f)
                close()
            }
        }.build()
        return _ProjectorScreen!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreen: ImageVector? = null
