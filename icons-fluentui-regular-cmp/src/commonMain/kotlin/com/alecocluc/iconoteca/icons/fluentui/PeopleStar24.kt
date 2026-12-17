package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleStar24: ImageVector
    get() {
        if (_PeopleStar24 != null) {
            return _PeopleStar24!!
        }
        _PeopleStar24 = ImageVector.Builder(
            name = "PeopleStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(7.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(17f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(4.25f, 13f)
                curveTo(3.01f, 13f, 2f, 14f, 2f, 15.25f)
                verticalLineToRelative(0.28f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 0.01f, 0.2f)
                curveToRelative(0.02f, 0.14f, 0.04f, 0.32f, 0.1f, 0.53f)
                curveToRelative(0.09f, 0.42f, 0.29f, 0.98f, 0.68f, 1.55f)
                curveTo(3.61f, 18.97f, 5.17f, 20f, 8f, 20f)
                curveToRelative(1.37f, 0f, 2.44f, -0.24f, 3.28f, -0.62f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.27f, -1.55f)
                curveToRelative(-0.65f, 0.38f, -1.6f, 0.67f, -3.01f, 0.67f)
                curveToRelative(-2.42f, 0f, -3.49f, -0.85f, -3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.52f, -1.43f)
                verticalLineToRelative(-0.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.48f)
                curveToRelative(0.25f, -0.48f, 0.56f, -0.92f, 0.91f, -1.32f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -0.89f, -0.18f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-4.94f, -3.08f)
                arcToRelative(0.58f, 0.58f, 0f, false, false, -1.12f, 0f)
                lineToRelative(-0.55f, 1.79f)
                horizontalLineToRelative(-1.8f)
                curveToRelative(-0.57f, 0f, -0.8f, 0.75f, -0.35f, 1.1f)
                lineToRelative(1.46f, 1.1f)
                lineToRelative(-0.56f, 1.79f)
                curveToRelative(-0.17f, 0.56f, 0.44f, 1.03f, 0.9f, 0.68f)
                lineToRelative(1.46f, -1.1f)
                lineToRelative(1.46f, 1.1f)
                curveToRelative(0.46f, 0.35f, 1.07f, -0.12f, 0.9f, -0.68f)
                lineToRelative(-0.56f, -1.79f)
                lineToRelative(1.46f, -1.1f)
                curveToRelative(0.46f, -0.35f, 0.22f, -1.1f, -0.35f, -1.1f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(-0.55f, -1.79f)
                close()
            }
        }.build()
        return _PeopleStar24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar24: ImageVector? = null
