package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity48: ImageVector
    get() {
        if (_PeopleCommunity48 != null) {
            return _PeopleCommunity48!!
        }
        _PeopleCommunity48 = ImageVector.Builder(
            name = "PeopleCommunity48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 11.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveTo(9.5f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(29f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(18.25f, 21f)
                arcTo(3.25f, 3.25f, 0f, false, false, 15f, 24.25f)
                verticalLineTo(32f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                verticalLineToRelative(-7.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-11.5f)
                close()
                moveToRelative(-5.1f, 1.99f)
                curveToRelative(-0.1f, 0.4f, -0.15f, 0.83f, -0.15f, 1.26f)
                verticalLineTo(32f)
                curveToRelative(0f, 3.46f, 1.6f, 6.54f, 4.09f, 8.56f)
                curveToRelative(-0.15f, 0.05f, -0.3f, 0.1f, -0.46f, 0.13f)
                arcTo(9f, 9f, 0f, false, true, 5.6f, 34.33f)
                lineToRelative(-1.48f, -5.55f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, -3.99f)
                lineToRelative(6.73f, -1.8f)
                close()
                moveToRelative(17.76f, 17.57f)
                curveTo(33.41f, 38.54f, 35f, 35.46f, 35f, 32f)
                verticalLineToRelative(-7.75f)
                curveToRelative(0f, -0.43f, -0.05f, -0.86f, -0.15f, -1.26f)
                lineToRelative(6.74f, 1.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, 3.99f)
                lineToRelative(-1.5f, 5.55f)
                arcToRelative(9f, 9f, 0f, false, true, -11.48f, 6.23f)
                close()
            }
        }.build()
        return _PeopleCommunity48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity48: ImageVector? = null
