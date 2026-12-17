package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Class24: ImageVector
    get() {
        if (_Class24 != null) {
            return _Class24!!
        }
        _Class24 = ImageVector.Builder(
            name = "Class24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 4.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 22f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 19.25f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -1.26f, 0.85f, -2.32f, 2f, -2.65f)
                verticalLineToRelative(1.65f)
                curveToRelative(-0.3f, 0.23f, -0.5f, 0.6f, -0.5f, 1f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.7f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(15f)
                verticalLineTo(2f)
                horizontalLineToRelative(2.25f)
                close()
                moveTo(14f, 2f)
                verticalLineToRelative(8.14f)
                curveToRelative(0f, 0.75f, -0.8f, 1.03f, -1.29f, 0.76f)
                lineToRelative(-0.08f, -0.05f)
                lineToRelative(-2.13f, -1.28f)
                lineToRelative(-2.08f, 1.25f)
                curveToRelative(-0.5f, 0.36f, -1.33f, 0.14f, -1.41f, -0.56f)
                lineTo(7f, 10.14f)
                verticalLineTo(2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5.52f)
                lineToRelative(1.57f, -0.95f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, 0.82f, -0.02f)
                lineToRelative(1.61f, 0.97f)
                verticalLineTo(3.5f)
                close()
            }
        }.build()
        return _Class24!!
    }

@Suppress("ObjectPropertyName")
private var _Class24: ImageVector? = null
