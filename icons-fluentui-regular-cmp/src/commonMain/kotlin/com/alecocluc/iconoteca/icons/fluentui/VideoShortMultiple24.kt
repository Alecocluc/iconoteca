package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShortMultiple24: ImageVector
    get() {
        if (_VideoShortMultiple24 != null) {
            return _VideoShortMultiple24!!
        }
        _VideoShortMultiple24 = ImageVector.Builder(
            name = "VideoShortMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 5f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.6f, 1.5f, 2.75f)
                verticalLineToRelative(8.5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 14.25f, 22f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.15f, 0f, -2.17f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(7.24f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(5.01f)
                close()
                moveToRelative(-4.25f, -3f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 16.25f)
                verticalLineToRelative(-11f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 1.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(8f, 8.75f)
                curveToRelative(0f, -0.97f, 1.07f, -1.57f, 1.9f, -1.06f)
                lineToRelative(3.26f, 2f)
                curveToRelative(0.79f, 0.48f, 0.79f, 1.64f, 0f, 2.13f)
                lineToRelative(-3.26f, 2f)
                curveToRelative(-0.83f, 0.5f, -1.9f, -0.1f, -1.9f, -1.07f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _VideoShortMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShortMultiple24: ImageVector? = null
