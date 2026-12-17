package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagMultiple16: ImageVector
    get() {
        if (_TagMultiple16 != null) {
            return _TagMultiple16!!
        }
        _TagMultiple16 = ImageVector.Builder(
            name = "TagMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.3f, 1.6f)
                lineTo(2.52f, 6.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.31f, 3.28f)
                curveToRelative(0.8f, 0.78f, 2.07f, 0.78f, 2.85f, 0f)
                lineToRelative(4.7f, -4.65f)
                arcToRelative(2f, 2f, 0f, false, false, 0.58f, -1.4f)
                lineTo(14f, 3f)
                arcTo(2f, 2f, 0f, false, false, 11.97f, 1f)
                lineToRelative(-3.26f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.42f, 0.59f)
                close()
                moveToRelative(4.05f, 3.06f)
                curveToRelative(-0.3f, 0.3f, -0.79f, 0.3f, -1.09f, 0f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0f, -1.08f)
                curveToRelative(0.3f, -0.3f, 0.8f, -0.3f, 1.1f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(2f, 9.75f)
                arcToRelative(2f, 2f, 0f, false, false, 0.46f, 2.11f)
                lineToRelative(1.96f, 1.97f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(3.48f, -3.48f)
                curveToRelative(0.28f, -0.28f, 0.44f, -0.67f, 0.44f, -1.06f)
                verticalLineTo(8.5f)
                lineToRelative(-3.92f, 3.92f)
                lineToRelative(-0.21f, 0.2f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(3f, 3f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, -0.2f, -0.2f)
                lineToRelative(-1.97f, -1.97f)
                arcTo(2f, 2f, 0f, false, true, 2f, 9.75f)
                close()
            }
        }.build()
        return _TagMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _TagMultiple16: ImageVector? = null
