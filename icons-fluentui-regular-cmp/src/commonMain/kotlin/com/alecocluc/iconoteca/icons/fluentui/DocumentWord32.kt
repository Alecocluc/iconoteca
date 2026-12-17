package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentWord32: ImageVector
    get() {
        if (_DocumentWord32 != null) {
            return _DocumentWord32!!
        }
        _DocumentWord32 = ImageVector.Builder(
            name = "DocumentWord32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 15f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 17.75f)
                verticalLineToRelative(9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14.25f, 30f)
                horizontalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 27.25f)
                verticalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 15f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(2.82f, -13f)
                curveToRelative(0.86f, 0f, 1.69f, 0.34f, 2.3f, 0.95f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.6f, 0.61f, 0.95f, 1.44f, 0.95f, 2.3f)
                verticalLineToRelative(14.82f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.26f)
                curveToRelative(0.47f, -0.56f, 0.8f, -1.25f, 0.94f, -2f)
                horizontalLineToRelative(5.32f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-5.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 16f, 9.75f)
                verticalLineTo(4f)
                horizontalLineTo(8.25f)
                curveTo(7.56f, 4f, 7f, 4.56f, 7f, 5.25f)
                verticalLineToRelative(8.25f)
                horizontalLineTo(5f)
                verticalLineTo(5.25f)
                curveTo(5f, 3.45f, 6.46f, 2f, 8.25f, 2f)
                horizontalLineToRelative(8.82f)
                close()
                moveToRelative(-4.04f, 15.92f)
                lineToRelative(-1.15f, 6.05f)
                lineToRelative(-1.21f, -6.05f)
                horizontalLineTo(8.28f)
                lineToRelative(-1.16f, 6.05f)
                lineToRelative(-1.17f, -6.05f)
                horizontalLineTo(4f)
                lineToRelative(1.9f, 9.16f)
                horizontalLineToRelative(2.38f)
                lineToRelative(1.22f, -5.5f)
                lineToRelative(1.17f, 5.5f)
                horizontalLineToRelative(2.36f)
                lineTo(15f, 17.92f)
                horizontalLineToRelative(-1.97f)
                close()
                moveTo(18f, 9.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.34f)
                lineTo(18f, 4.41f)
                verticalLineToRelative(5.34f)
                close()
            }
        }.build()
        return _DocumentWord32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentWord32: ImageVector? = null
