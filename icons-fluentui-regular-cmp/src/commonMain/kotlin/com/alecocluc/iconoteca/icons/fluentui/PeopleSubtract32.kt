package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleSubtract32: ImageVector
    get() {
        if (_PeopleSubtract32 != null) {
            return _PeopleSubtract32!!
        }
        _PeopleSubtract32 = ImageVector.Builder(
            name = "PeopleSubtract32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(5f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(23f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(-1.9f, 6.2f)
                arcTo(3f, 3f, 0f, false, false, 16f, 17f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.3f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 0.15f, 0.9f)
                curveToRelative(0.14f, 0.55f, 0.43f, 1.28f, 1f, 2f)
                curveTo(4.32f, 24.72f, 6.52f, 26f, 10.5f, 26f)
                curveToRelative(1.43f, 0f, 2.63f, -0.17f, 3.63f, -0.45f)
                arcToRelative(9.06f, 9.06f, 0f, false, true, -0.12f, -2.06f)
                curveToRelative(-0.87f, 0.3f, -2f, 0.51f, -3.51f, 0.51f)
                curveToRelative(-3.52f, 0f, -5.07f, -1.12f, -5.77f, -2.02f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, -0.72f, -1.7f)
                lineTo(4f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10.52f)
                curveToRelative(0.44f, -0.67f, 0.97f, -1.27f, 1.58f, -1.8f)
                close()
                moveTo(30.5f, 24f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(18f, 23.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _PeopleSubtract32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSubtract32: ImageVector? = null
