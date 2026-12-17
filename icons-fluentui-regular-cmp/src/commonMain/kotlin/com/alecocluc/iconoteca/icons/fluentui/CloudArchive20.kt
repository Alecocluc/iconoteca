package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArchive20: ImageVector
    get() {
        if (_CloudArchive20 != null) {
            return _CloudArchive20!!
        }
        _CloudArchive20 = ImageVector.Builder(
            name = "CloudArchive20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                curveToRelative(1.24f, 0f, 2.32f, 0.7f, 2.88f, 1.75f)
                horizontalLineToRelative(-1.21f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -1.67f, -0.75f)
                horizontalLineToRelative(-0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                curveTo(13.45f, 6.32f, 12.11f, 5f, 10f, 5f)
                reflectiveCurveTo(6.55f, 6.32f, 6.35f, 8.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 11.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 14f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 11.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 5.9f, 7.18f, 4f, 10f, 4f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(8f, 2f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-4.5f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _CloudArchive20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArchive20: ImageVector? = null
