package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneSpanIn28: ImageVector
    get() {
        if (_PhoneSpanIn28 != null) {
            return _PhoneSpanIn28!!
        }
        _PhoneSpanIn28 = ImageVector.Builder(
            name = "PhoneSpanIn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6f, 4.75f)
                verticalLineToRelative(5.13f)
                curveToRelative(0.45f, -0.3f, 0.98f, -0.42f, 1.5f, -0.37f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.76f)
                curveToRelative(0.52f, -0.05f, 1.05f, 0.07f, 1.5f, 0.37f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveTo(25f, 14.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.69f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.72f, -1.72f)
                horizontalLineToRelative(4.69f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveToRelative(-3f, 4.87f)
                curveToRelative(-0.45f, 0.3f, -0.98f, 0.42f, -1.5f, 0.37f)
                verticalLineToRelative(3.26f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(8.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-3.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.5f, -0.37f)
                verticalLineToRelative(3.63f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 23.25f)
                verticalLineToRelative(-3.63f)
                close()
                moveTo(7.5f, 11.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.78f, 1.24f)
                lineTo(8.44f, 14f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.28f, -0.18f)
                close()
            }
        }.build()
        return _PhoneSpanIn28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanIn28: ImageVector? = null
