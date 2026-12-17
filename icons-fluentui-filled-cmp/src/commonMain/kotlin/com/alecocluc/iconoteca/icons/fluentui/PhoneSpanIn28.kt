package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneSpanIn28: ImageVector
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
                curveToRelative(0.87f, -0.59f, 2.07f, -0.5f, 2.84f, 0.28f)
                lineToRelative(3f, 3f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.77f, 0.77f, -1.97f, 0.87f, -2.84f, 0.28f)
                verticalLineToRelative(3.63f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 23.25f)
                verticalLineToRelative(-3.63f)
                curveToRelative(-0.87f, 0.59f, -2.07f, 0.5f, -2.84f, -0.28f)
                lineToRelative(-3f, -3f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineToRelative(3f, -3f)
                arcTo(2.25f, 2.25f, 0f, false, true, 22f, 9.88f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveTo(6.72f, 12.28f)
                lineTo(8.44f, 14f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                close()
                moveToRelative(14.56f, 0f)
                lineTo(19.56f, 14f)
                horizontalLineToRelative(4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.69f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _PhoneSpanIn28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanIn28: ImageVector? = null
