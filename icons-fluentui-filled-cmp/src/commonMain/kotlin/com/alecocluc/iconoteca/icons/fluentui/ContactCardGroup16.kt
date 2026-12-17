package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContactCardGroup16: ImageVector
    get() {
        if (_ContactCardGroup16 != null) {
            return _ContactCardGroup16!!
        }
        _ContactCardGroup16 = ImageVector.Builder(
            name = "ContactCardGroup16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(10f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(6f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(3.75f, 8f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                reflectiveCurveTo(7f, 11f, 5f, 11f)
                reflectiveCurveTo(3f, 9.5f, 3f, 9.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(8.5f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-0.56f, 3.7f)
                arcTo(2.4f, 2.4f, 0f, false, false, 8f, 9.56f)
                verticalLineToRelative(-0.81f)
                curveToRelative(0f, -0.27f, -0.06f, -0.52f, -0.17f, -0.75f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.07f)
                lineToRelative(0.01f, -0.05f)
                close()
            }
        }.build()
        return _ContactCardGroup16!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardGroup16: ImageVector? = null
