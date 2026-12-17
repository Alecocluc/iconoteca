package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ProjectorScreen: ImageVector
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
                moveTo(216f, 78f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 48f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 40f, 78f)
                horizontalLineToRelative(2f)
                verticalLineTo(178f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(20.84f)
                arcToRelative(22f, 22f, 0f, true, false, 12f, 0f)
                verticalLineTo(190f)
                horizontalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(214f)
                verticalLineTo(78f)
                close()
                moveTo(138f, 232f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 232f)
                close()
                moveTo(38f, 64f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 64f)
                close()
                moveTo(202f, 178f)
                horizontalLineTo(54f)
                verticalLineTo(78f)
                horizontalLineTo(202f)
                close()
            }
        }.build()
        return _ProjectorScreen!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectorScreen: ImageVector? = null
