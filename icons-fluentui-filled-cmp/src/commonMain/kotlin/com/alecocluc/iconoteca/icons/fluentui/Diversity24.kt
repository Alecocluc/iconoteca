package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Diversity24: ImageVector
    get() {
        if (_Diversity24 != null) {
            return _Diversity24!!
        }
        _Diversity24 = ImageVector.Builder(
            name = "Diversity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 3f)
                curveTo(14.01f, 3f, 13f, 4f, 13f, 5.25f)
                verticalLineToRelative(3.5f)
                curveTo(13f, 9.99f, 14f, 11f, 15.25f, 11f)
                horizontalLineToRelative(3.5f)
                curveTo(19.99f, 11f, 21f, 10f, 21f, 8.75f)
                verticalLineToRelative(-3.5f)
                curveTo(21f, 4.01f, 20f, 3f, 18.75f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-6.8f, 0.9f)
                curveToRelative(-0.6f, -1.2f, -2.3f, -1.2f, -2.9f, 0f)
                lineTo(3.18f, 8.6f)
                arcTo(1.64f, 1.64f, 0f, false, false, 4.63f, 11f)
                horizontalLineToRelative(4.74f)
                curveToRelative(1.22f, 0f, 2f, -1.3f, 1.45f, -2.39f)
                lineTo(8.45f, 3.9f)
                close()
                moveTo(3f, 17f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13.38f, -4.26f)
                curveToRelative(0.38f, -0.22f, 0.86f, -0.22f, 1.25f, 0f)
                lineToRelative(2.74f, 1.6f)
                curveToRelative(0.39f, 0.21f, 0.63f, 0.63f, 0.63f, 1.07f)
                verticalLineToRelative(3.18f)
                curveToRelative(0f, 0.44f, -0.24f, 0.86f, -0.63f, 1.08f)
                lineToRelative(-2.75f, 1.59f)
                curveToRelative(-0.38f, 0.22f, -0.86f, 0.22f, -1.25f, 0f)
                lineToRelative(-2.74f, -1.6f)
                arcTo(1.25f, 1.25f, 0f, false, true, 13f, 18.6f)
                verticalLineTo(15.4f)
                curveToRelative(0f, -0.44f, 0.24f, -0.86f, 0.63f, -1.08f)
                lineToRelative(2.74f, -1.59f)
                close()
            }
        }.build()
        return _Diversity24!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity24: ImageVector? = null
