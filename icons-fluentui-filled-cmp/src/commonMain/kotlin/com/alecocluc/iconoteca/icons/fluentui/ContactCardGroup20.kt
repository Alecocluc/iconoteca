package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardGroup20: ImageVector
    get() {
        if (_ContactCardGroup20 != null) {
            return _ContactCardGroup20!!
        }
        _ContactCardGroup20 = ImageVector.Builder(
            name = "ContactCardGroup20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(12f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(4f, 10.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                verticalLineToRelative(0.81f)
                curveToRelative(-0.02f, 0.16f, -0.1f, 0.58f, -0.5f, 0.92f)
                curveToRelative(-0.33f, 0.29f, -0.86f, 0.52f, -1.75f, 0.52f)
                curveTo(4f, 13f, 4f, 11.5f, 4f, 11.5f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(6.25f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(4.25f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-1.07f, 3.98f)
                arcToRelative(2.26f, 2.26f, 0f, false, false, 0.07f, -0.41f)
                verticalLineTo(10.75f)
                curveToRelative(0f, -0.27f, -0.06f, -0.52f, -0.17f, -0.75f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-0.26f)
                curveToRelative(0.1f, -0.2f, 0.16f, -0.37f, 0.2f, -0.52f)
                close()
            }
        }.build()
        return _ContactCardGroup20!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardGroup20: ImageVector? = null
