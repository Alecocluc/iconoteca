package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonRibbon16: ImageVector
    get() {
        if (_PersonRibbon16 != null) {
            return _PersonRibbon16!!
        }
        _PersonRibbon16 = ImageVector.Builder(
            name = "PersonRibbon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 12.62f)
                verticalLineToRelative(1.07f)
                curveToRelative(-0.59f, 0.2f, -1.26f, 0.31f, -2f, 0.31f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(5.03f)
                curveToRelative(-0.14f, 0.28f, -0.32f, 0.64f, -0.4f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.44f, 1.43f, 3f, 4f, 3f)
                arcToRelative(5.1f, 5.1f, 0f, false, false, 2f, -0.38f)
                close()
                moveTo(8f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 8f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(13f, 13f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.73f, 0f, 1.41f, -0.2f, 2f, -0.54f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 0.2f, -0.21f, 0.31f, -0.38f, 0.21f)
                lineTo(13f, 15f)
                lineToRelative(-1.62f, 0.96f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.38f, -0.21f)
                verticalLineToRelative(-2.29f)
                curveToRelative(0.59f, 0.34f, 1.27f, 0.54f, 2f, 0.54f)
                close()
            }
        }.build()
        return _PersonRibbon16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRibbon16: ImageVector? = null
