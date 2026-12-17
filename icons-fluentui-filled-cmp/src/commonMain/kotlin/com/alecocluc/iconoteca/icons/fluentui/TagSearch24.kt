package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagSearch24: ImageVector
    get() {
        if (_TagSearch24 != null) {
            return _TagSearch24!!
        }
        _TagSearch24 = ImageVector.Builder(
            name = "TagSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4.25f)
                curveTo(22f, 3.01f, 21f, 2f, 19.75f, 2f)
                horizontalLineToRelative(-5.47f)
                curveToRelative(-0.86f, 0f, -1.69f, 0.34f, -2.3f, 0.95f)
                lineToRelative(-8.5f, 8.51f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(4.47f, 4.45f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineToRelative(0.1f, -0.1f)
                arcTo(5.48f, 5.48f, 0f, false, true, 16.5f, 11f)
                curveToRelative(1.53f, 0f, 2.92f, 0.63f, 3.92f, 1.64f)
                lineToRelative(0.63f, -0.63f)
                curveToRelative(0.6f, -0.61f, 0.95f, -1.44f, 0.95f, -2.3f)
                verticalLineTo(4.25f)
                close()
                moveTo(15.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(4.67f, 12.1f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.61f, 2.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                close()
                moveToRelative(-0.67f, -2.6f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _TagSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _TagSearch24: ImageVector? = null
