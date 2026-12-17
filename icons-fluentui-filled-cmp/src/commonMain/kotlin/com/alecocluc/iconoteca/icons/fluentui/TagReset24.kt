package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagReset24: ImageVector
    get() {
        if (_TagReset24 != null) {
            return _TagReset24!!
        }
        _TagReset24 = ImageVector.Builder(
            name = "TagReset24",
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
                arcTo(6f, 6f, 0f, false, true, 12f, 18f)
                curveToRelative(0f, -0.55f, 0.26f, -1.05f, 0.66f, -1.37f)
                lineTo(11f, 15f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineToRelative(2f, -2f)
                arcTo(1.75f, 1.75f, 0f, false, true, 15.98f, 12f)
                horizontalLineTo(18f)
                arcToRelative(6f, 6f, 0f, false, true, 2.5f, 0.55f)
                lineToRelative(0.55f, -0.54f)
                curveToRelative(0.6f, -0.61f, 0.95f, -1.44f, 0.95f, -2.3f)
                verticalLineTo(4.25f)
                close()
                moveTo(15.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(-0.72f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                horizontalLineTo(18f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, 5f, -5f)
                horizontalLineToRelative(-3.94f)
                lineToRelative(0.72f, -0.72f)
                close()
            }
        }.build()
        return _TagReset24!!
    }

@Suppress("ObjectPropertyName")
private var _TagReset24: ImageVector? = null
