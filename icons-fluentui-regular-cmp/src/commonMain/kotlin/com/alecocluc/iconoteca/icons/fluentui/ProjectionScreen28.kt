package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProjectionScreen28: ImageVector
    get() {
        if (_ProjectionScreen28 != null) {
            return _ProjectionScreen28!!
        }
        _ProjectionScreen28 = ImageVector.Builder(
            name = "ProjectionScreen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, 3.73f)
                verticalLineToRelative(9.52f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(6f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(6.73f)
                arcTo(2f, 2f, 0f, false, false, 24f, 3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0.5f, 4f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(9.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.75f, 19f)
                horizontalLineTo(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _ProjectionScreen28!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreen28: ImageVector? = null
