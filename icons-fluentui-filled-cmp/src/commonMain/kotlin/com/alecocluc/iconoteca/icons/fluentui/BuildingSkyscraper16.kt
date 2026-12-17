package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BuildingSkyscraper16: ImageVector
    get() {
        if (_BuildingSkyscraper16 != null) {
            return _BuildingSkyscraper16!!
        }
        _BuildingSkyscraper16 = ImageVector.Builder(
            name = "BuildingSkyscraper16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.75f)
                arcTo(0.25f, 0.25f, 0f, false, false, 6.75f, 1f)
                close()
                moveTo(8.5f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(3f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(0.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(3f, 6.45f)
                curveToRelative(0f, -0.61f, 0.32f, -1.15f, 0.81f, -1.45f)
                horizontalLineTo(9.2f)
                curveToRelative(0.49f, 0.3f, 0.81f, 0.84f, 0.81f, 1.45f)
                verticalLineToRelative(0.05f)
                horizontalLineToRelative(0.3f)
                arcToRelative(3.7f, 3.7f, 0f, false, true, 3.7f, 3.7f)
                verticalLineToRelative(3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.1f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.4f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.4f)
                verticalLineTo(14f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.45f)
                close()
                moveToRelative(10f, 3.75f)
                curveToRelative(0f, -1.5f, -1.2f, -2.7f, -2.7f, -2.7f)
                horizontalLineTo(10f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2.8f)
                close()
                moveTo(6f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(1.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(6f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(1.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _BuildingSkyscraper16!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingSkyscraper16: ImageVector? = null
