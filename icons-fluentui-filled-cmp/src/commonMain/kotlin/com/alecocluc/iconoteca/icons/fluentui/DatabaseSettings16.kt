package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseSettings16: ImageVector
    get() {
        if (_DatabaseSettings16 != null) {
            return _DatabaseSettings16!!
        }
        _DatabaseSettings16 = ImageVector.Builder(
            name = "DatabaseSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.07f, 7.75f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.33f, -0.35f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.32f, 0.84f, 0.52f)
                lineToRelative(-0.13f, 0.42f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, 1.01f)
                lineToRelative(-0.45f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 2.48f)
                lineToRelative(0.15f, 0.55f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.37f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.35f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.35f, -0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, -1.01f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.48f)
                lineToRelative(-0.16f, -0.56f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.36f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.37f)
                close()
                moveTo(3f, 5.49f)
                curveTo(4.06f, 6.4f, 5.86f, 7f, 8f, 7f)
                horizontalLineToRelative(0.35f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.12f, 7.97f)
                curveTo(4.77f, 14.8f, 3f, 13.79f, 3f, 12.5f)
                verticalLineTo(5.49f)
                close()
                moveToRelative(8.5f, 5.01f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(8f, 1f)
                curveToRelative(2.76f, 0f, 5f, 1.12f, 5f, 2.5f)
                reflectiveCurveTo(10.76f, 6f, 8f, 6f)
                reflectiveCurveTo(3f, 4.88f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 1f, 8f, 1f)
                close()
            }
        }.build()
        return _DatabaseSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseSettings16: ImageVector? = null
